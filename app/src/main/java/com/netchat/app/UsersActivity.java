package com.netchat.app;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class UsersActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private FloatingActionButton _fab;
	private HashMap<String, Object> map = new HashMap<>();
	private double n = 0;
	private String members = "";
	private String childkey = "";
	private double total = 0;
	private double time = 0;
	private boolean dark = false;
	
	private ArrayList<HashMap<String, Object>> listMap = new ArrayList<>();
	private ArrayList<String> chat = new ArrayList<>();
	
	private TextView textview1;
	private ListView listview1;
	
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private FirebaseAuth Authentication;
	private OnCompleteListener<AuthResult> _Authentication_create_user_listener;
	private OnCompleteListener<AuthResult> _Authentication_sign_in_listener;
	private OnCompleteListener<Void> _Authentication_reset_password_listener;
	private OnCompleteListener<Void> Authentication_updateEmailListener;
	private OnCompleteListener<Void> Authentication_updatePasswordListener;
	private OnCompleteListener<Void> Authentication_emailVerificationSentListener;
	private OnCompleteListener<Void> Authentication_deleteUserListener;
	private OnCompleteListener<Void> Authentication_updateProfileListener;
	private OnCompleteListener<AuthResult> Authentication_phoneAuthListener;
	private OnCompleteListener<AuthResult> Authentication_googleSignInListener;
	private Intent intent = new Intent();
	private SharedPreferences data;
	private Calendar date = Calendar.getInstance();
	private DatabaseReference Chat = _firebase.getReference("Chat");
	private ChildEventListener _Chat_child_listener;
	private AlertDialog.Builder Dialog;
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.users);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		_fab = findViewById(R.id._fab);
		textview1 = findViewById(R.id.textview1);
		listview1 = findViewById(R.id.listview1);
		Authentication = FirebaseAuth.getInstance();
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		Dialog = new AlertDialog.Builder(this);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		listview1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (data.getString("membros", "").contains(listMap.get((int)_position).get("uid").toString())) {
					data.edit().putString("membros", data.getString("membros", "").replace(listMap.get((int)_position).get("uid").toString(), "")).commit();
					total--;
				} else {
					data.edit().putString("membros", data.getString("membros", "").concat(listMap.get((int)_position).get("uid").toString())).commit();
					total++;
				}
				((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
			}
		});
		
		listview1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
			@Override
			public boolean onItemLongClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				Dialog.setTitle("Options");
				Dialog.setMessage("Add verified badge for this user?");
				Dialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						map = new HashMap<>();
						map.put("selo", "true");
						Contas.child(listMap.get((int)_position).get("uid").toString()).updateChildren(map);
					}
				});
				Dialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				Dialog.create().show();
				return true;
			}
		});
		
		_fab.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (data.getString("create", "").equals("true")) {
					data.edit().remove("chat-key").commit();
					intent.setClass(getApplicationContext(), CreateActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
					startActivity(intent);
				} else {
					Dialog = new
					AlertDialog.Builder(UsersActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
					Dialog.setTitle("Add member");
					Dialog.setMessage("Do you really want to add?".concat(String.valueOf((long)(total)).concat("to the group ?")));
					Dialog.setPositiveButton("To add", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							map = new HashMap<>();
							map.put("membros", data.getString("membros", "").concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
							Chat.child(getIntent().getStringExtra("chat-key")).updateChildren(map);
							intent.setClass(getApplicationContext(), HomeActivity.class);
							intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
							startActivity(intent);
						}
					});
					Dialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							finish();
						}
					});
					Dialog.create().show();
				}
			}
		});
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (!_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						if (data.getString("create", "").equals("true")) {
							time = (date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000));
							date = Calendar.getInstance();
							map = new HashMap<>();
							map.put("nome", _childValue.get("nome").toString());
							map.put("foto", _childValue.get("foto").toString());
							map.put("email", _childValue.get("email").toString());
							map.put("uid", _childValue.get("uid").toString());
							map.put("tempo", String.valueOf((long)(time)));
							map.put("data", _childValue.get("data").toString());
							map.put("hora", _childValue.get("hora").toString());
							map.put("horas", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (60 * 60000))));
							if (!(time > 6)) {
								listMap.add(map);
								_SortMap(listMap, "horas", true, true);
								listview1.setAdapter(new Listview1Adapter(listMap));
								((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
							}
						} else {
							if (data.getString("membros", "").contains(_childValue.get("uid").toString())) {
								
							} else {
								time = (date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000));
								date = Calendar.getInstance();
								map = new HashMap<>();
								map.put("nome", _childValue.get("nome").toString());
								map.put("foto", _childValue.get("foto").toString());
								map.put("email", _childValue.get("email").toString());
								map.put("uid", _childValue.get("uid").toString());
								map.put("tempo", String.valueOf((long)(time)));
								map.put("data", _childValue.get("data").toString());
								map.put("hora", _childValue.get("hora").toString());
								map.put("horas", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (60 * 60000))));
								if (!(time > 6)) {
									listMap.add(map);
									_SortMap(listMap, "horas", true, true);
									listview1.setAdapter(new Listview1Adapter(listMap));
									((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
								}
							}
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Contas.addChildEventListener(_Contas_child_listener);
		
		_Chat_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Chat.addChildEventListener(_Chat_child_listener);
		
		Authentication_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Authentication_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Authentication_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Authentication_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Authentication_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		setTitle("New group");
		childkey = "";
		total = 0;
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			Dialog = new
			AlertDialog.Builder(UsersActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
			listview1.setBackgroundColor(0xFF1A1A1A);
			textview1.setBackgroundColor(0xFF1A1A1A);
			textview1.setTextColor(0xFFEEEEEE);
			getWindow().setStatusBarColor(0xFF212121);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF212121));
		} else {
			fordark.edit().putString("darkmode", "false").commit();
			Dialog = new
			AlertDialog.Builder(UsersActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_LIGHT);
			dark = false;
			listview1.setBackgroundColor(0xFFFFFFFF);
			textview1.setBackgroundColor(0xFFFFFFFF);
			textview1.setTextColor(0xFF000000);
			getWindow().setStatusBarColor(0xFF5294C3);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
		}
	}
	
	public void _SortMap(final ArrayList<HashMap<String, Object>> _listMap, final String _key, final boolean _isNumber, final boolean _Ascending) {
		final Object _keyObject = _key;
		Collections.sort(_listMap, new Comparator<HashMap<String,Object>>(){
			public int compare(HashMap<String,Object> _compareMap1, HashMap<String,Object> _compareMap2){
				if (_isNumber) {
					int _count1 = Integer.valueOf(_compareMap1.get(_key).toString());
					int _count2 = Integer.valueOf(_compareMap2.get(_key).toString());
					if (_Ascending) {
						return _count1 < _count2 ? -1 : _count1 < _count2 ? 1 : 0;
					} else {
						return _count1 > _count2 ? -1 : _count1 > _count2 ? 1 : 0;
					}
				} else {
					if (_Ascending) {
						return (_compareMap1.get(_key).toString()).compareTo(_compareMap2.get(_key).toString());
					} else {
						return (_compareMap2.get(_key).toString()).compareTo(_compareMap1.get(_key).toString());
					}
				}
			}});
		///Use true or false blocks if sorting number of listmap
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_list_users, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final TextView textview3 = _view.findViewById(R.id.textview3);
			final ImageView imageview2 = _view.findViewById(R.id.imageview2);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final TextView textview2 = _view.findViewById(R.id.textview2);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			
			imageview1.setImageResource(R.drawable.icon_user_profile);
			textview3.setVisibility(View.GONE);
			if (_data.get((int)_position).get("nome").toString().trim().equals("")) {
				textview1.setText("Anonim");
			} else {
				textview1.setText(_data.get((int)_position).get("nome").toString());
			}
			android.graphics.drawable.GradientDrawable IABHDBA = new android.graphics.drawable.GradientDrawable();
			IABHDBA.setColor(Color.parseColor("#ffffff"));
			IABHDBA.setCornerRadius(100f);
			imageview1.setClipToOutline(true);
			imageview1.setBackground(IABHDBA);
			
			if (data.getString("membros", "").contains(listMap.get((int)_position).get("uid").toString())) {
				imageview2.setVisibility(View.VISIBLE);
			} else {
				imageview2.setVisibility(View.GONE);
			}
			if (_data.get((int)_position).containsKey("selo")) {
				if (_data.get((int)_position).get("selo").toString().equals("true")) {
					
				}
			}
			if (_data.get((int)_position).get("foto").toString().equals("")) {
				
			} else {
				Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("foto").toString())).into(imageview1);
			}
			if (Double.parseDouble(_data.get((int)_position).get("tempo").toString()) == 0) {
				textview2.setText("Last seen".concat(_data.get((int)_position).get("hora").toString()));
			} else {
				if (Double.parseDouble(_data.get((int)_position).get("tempo").toString()) < 2) {
					textview2.setText("Last seen yesterday".concat(_data.get((int)_position).get("hora").toString()));
				} else {
					textview2.setText("Last seen".concat(_data.get((int)_position).get("data").toString()));
				}
			}
			if (fordark.getString("darkmode", "").equals("true")) {
				dark = true;
				linear1.setBackgroundColor(0xFF212121);
				textview1.setTextColor(0xFFFFFFFF);
			} else {
				fordark.edit().putString("darkmode", "false").commit();
				dark = false;
				linear1.setBackgroundColor(0xFFEEEEEE);
				textview1.setTextColor(0xFF000000);
			}
			
			return _view;
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}