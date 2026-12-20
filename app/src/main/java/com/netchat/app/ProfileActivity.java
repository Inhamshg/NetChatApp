package com.netchat.app;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Build;
import android.provider.MediaStore;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.AppBarLayout;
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
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import java.io.*;
import java.io.File;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class ProfileActivity extends AppCompatActivity {
	
	public final int REQ_CD_CAMERA = 101;
	public final int REQ_CD_FILEPICKER = 102;
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String Name = "";
	private HashMap<String, Object> map = new HashMap<>();
	private boolean dark = false;
	
	private ArrayList<String> str = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear2;
	private LinearLayout linear13;
	private LinearLayout linear11;
	private ImageView imageview1;
	private ImageView image_add_img;
	private LinearLayout linear15;
	private LinearLayout linear16;
	private TextView textview2;
	private TextView textview3;
	private TextView textview1;
	private ImageView imageview2;
	
	private Intent Camera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
	private File _file_Camera;
	private Intent FilePicker = new Intent(Intent.ACTION_GET_CONTENT);
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private FirebaseAuth FireBaseAuth;
	private OnCompleteListener<AuthResult> _FireBaseAuth_create_user_listener;
	private OnCompleteListener<AuthResult> _FireBaseAuth_sign_in_listener;
	private OnCompleteListener<Void> _FireBaseAuth_reset_password_listener;
	private OnCompleteListener<Void> FireBaseAuth_updateEmailListener;
	private OnCompleteListener<Void> FireBaseAuth_updatePasswordListener;
	private OnCompleteListener<Void> FireBaseAuth_emailVerificationSentListener;
	private OnCompleteListener<Void> FireBaseAuth_deleteUserListener;
	private OnCompleteListener<Void> FireBaseAuth_updateProfileListener;
	private OnCompleteListener<AuthResult> FireBaseAuth_phoneAuthListener;
	private OnCompleteListener<AuthResult> FireBaseAuth_googleSignInListener;
	private StorageReference Fotos = _firebase_storage.getReference("Fotos");
	private OnCompleteListener<Uri> _Fotos_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Fotos_download_success_listener;
	private OnSuccessListener _Fotos_delete_success_listener;
	private OnProgressListener _Fotos_upload_progress_listener;
	private OnProgressListener _Fotos_download_progress_listener;
	private OnFailureListener _Fotos_failure_listener;
	private Calendar Date = Calendar.getInstance();
	private DatabaseReference Status = _firebase.getReference("Status");
	private ChildEventListener _Status_child_listener;
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.profile);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1000);
		} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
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
		linear1 = findViewById(R.id.linear1);
		linear2 = findViewById(R.id.linear2);
		linear13 = findViewById(R.id.linear13);
		linear11 = findViewById(R.id.linear11);
		imageview1 = findViewById(R.id.imageview1);
		image_add_img = findViewById(R.id.image_add_img);
		linear15 = findViewById(R.id.linear15);
		linear16 = findViewById(R.id.linear16);
		textview2 = findViewById(R.id.textview2);
		textview3 = findViewById(R.id.textview3);
		textview1 = findViewById(R.id.textview1);
		imageview2 = findViewById(R.id.imageview2);
		_file_Camera = FileUtil.createNewPictureFile(getApplicationContext());
		Uri _uri_Camera;
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
			_uri_Camera = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".provider", _file_Camera);
		} else {
			_uri_Camera = Uri.fromFile(_file_Camera);
		}
		Camera.putExtra(MediaStore.EXTRA_OUTPUT, _uri_Camera);
		Camera.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
		FilePicker.setType("image/*");
		FilePicker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		FireBaseAuth = FirebaseAuth.getInstance();
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		image_add_img.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bs_base = new com.google.android.material.bottomsheet.BottomSheetDialog(ProfileActivity.this);
				
				View layBase = getLayoutInflater().inflate(R.layout.layout_midia_option, null);
				
				bs_base.setContentView(layBase);
				
				
				
				LinearLayout lna1 = (LinearLayout)layBase.findViewById(R.id.linear_open_camera);
				
				LinearLayout lna2 = (LinearLayout)layBase.findViewById(R.id.linear_open_gallery);
				
				LinearLayout lna3 = (LinearLayout)layBase.findViewById(R.id.linear_open_document);
				
				
				
				lna1.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						bs_base.dismiss();
						
						
						startActivityForResult(Camera, REQ_CD_CAMERA);
					} });
				lna2.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						bs_base.dismiss();
						
						
						startActivityForResult(FilePicker, REQ_CD_FILEPICKER);
					} });
				lna3.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						bs_base.dismiss();
						
						
					} });
				bs_base.show();
			}
		});
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final AlertDialog dialog = new AlertDialog.Builder(ProfileActivity.this, R.style.CustomAlertDialogTheme).create();
				LayoutInflater inflater = getLayoutInflater();
				
				View convertView = (View) inflater.inflate(R.layout.layout_edit_name, null);
				dialog.setView(convertView);
				
				// Arka plan ve köşe yuvarlaklığı için
				if (dialog.getWindow() != null) {
					dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_background);
				}
				
				LinearLayout edittext = (LinearLayout) convertView.findViewById(R.id.linear2);
				Button btn1 = (Button) convertView.findViewById(R.id.button1);
				// Buton stilini özelleştirme
				btn1.setBackgroundResource(R.drawable.button_background);
				btn1.setTextColor(Color.WHITE);
				btn1.setAllCaps(false);
				btn1.setTextSize(14);
				
				// Modern EditText oluşturma
				final EditText myedit = new EditText(ProfileActivity.this);
				myedit.setHint("Enter your name here");
				myedit.setTextColor(Color.WHITE);
				myedit.setHintTextColor(Color.parseColor("#AAAAAA"));
				myedit.setBackgroundResource(R.drawable.edittext_background);
				myedit.setPadding(40, 40, 40, 40);
				
				// Layout parametreleri
				LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
				LinearLayout.LayoutParams.MATCH_PARENT,
				LinearLayout.LayoutParams.WRAP_CONTENT
				);
				params.setMargins(0, 20, 0, 0);
				myedit.setLayoutParams(params);
				
				// Input type ve diğer özellikler
				myedit.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS);
				myedit.setTextSize(16);
				myedit.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);
				
				edittext.addView(myedit);
				btn1.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						
						Name = myedit.getText().toString().trim();
						if (Name.trim().equals("")) {
							SKUtil.showMessage(getApplicationContext(), "Enter your name");
						} else {
							map = new HashMap<>();
							map.put("nome", Name.trim());
							Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
							Status.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
							dialog.dismiss();
						}
					}
					
				});
				dialog.show();
			}
		});
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					textview2.setText(_childValue.get("nome").toString());
					if (!_childValue.get("foto").toString().equals("")) {
						Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(imageview1);
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					textview2.setText(_childValue.get("nome").toString());
					if (!_childValue.get("foto").toString().equals("")) {
						Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(imageview1);
					}
				}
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
		
		_Fotos_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				map = new HashMap<>();
				map.put("foto", _downloadUrl);
				Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
				_ProgresbarDimiss();
			}
		};
		
		_Fotos_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_Fotos_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
		
		_Status_child_listener = new ChildEventListener() {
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
		Status.addChildEventListener(_Status_child_listener);
		
		FireBaseAuth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		FireBaseAuth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		FireBaseAuth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		FireBaseAuth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		FireBaseAuth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		FireBaseAuth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		FireBaseAuth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_FireBaseAuth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_FireBaseAuth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_FireBaseAuth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		setTitle("Profile");
		android.graphics.drawable.GradientDrawable EFJDGHD = new android.graphics.drawable.GradientDrawable();
		EFJDGHD.setColor(Color.parseColor("#ffffff"));
		EFJDGHD.setCornerRadius(500f);
		imageview1.setClipToOutline(true);
		imageview1.setBackground(EFJDGHD);
		
		android.graphics.drawable.GradientDrawable HDDFDCF = new android.graphics.drawable.GradientDrawable();
		HDDFDCF.setColor(Color.parseColor("#FF03A9F4"));
		HDDFDCF.setCornerRadius(100);
		image_add_img.setBackground(HDDFDCF);
	}
	private ProgressDialog prog;
	{
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_CAMERA:
			if (_resultCode == Activity.RESULT_OK) {
				String _filePath = _file_Camera.getAbsolutePath();
				
				Date = Calendar.getInstance();
				Fotos.child(String.valueOf((long)(Date.getTimeInMillis()))).putFile(Uri.fromFile(new File(_filePath))).addOnFailureListener(_Fotos_failure_listener).addOnProgressListener(_Fotos_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
					@Override
					public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
						return Fotos.child(String.valueOf((long)(Date.getTimeInMillis()))).getDownloadUrl();
					}}).addOnCompleteListener(_Fotos_upload_success_listener);
				_ProgresbarShow("Loading...");
			}
			else {
				
			}
			break;
			
			case REQ_CD_FILEPICKER:
			if (_resultCode == Activity.RESULT_OK) {
				ArrayList<String> _filePath = new ArrayList<>();
				if (_data != null) {
					if (_data.getClipData() != null) {
						for (int _index = 0; _index < _data.getClipData().getItemCount(); _index++) {
							ClipData.Item _item = _data.getClipData().getItemAt(_index);
							_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _item.getUri()));
						}
					}
					else {
						_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _data.getData()));
					}
				}
				Date = Calendar.getInstance();
				Fotos.child(String.valueOf((long)(Date.getTimeInMillis()))).putFile(Uri.fromFile(new File(_filePath.get((int)(0))))).addOnFailureListener(_Fotos_failure_listener).addOnProgressListener(_Fotos_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
					@Override
					public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
						return Fotos.child(String.valueOf((long)(Date.getTimeInMillis()))).getDownloadUrl();
					}}).addOnCompleteListener(_Fotos_upload_success_listener);
				_ProgresbarShow("Loading...");
			}
			else {
				
			}
			break;
			default:
			break;
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			getWindow().setStatusBarColor(0xFF212121);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF212121));
			linear1.setBackgroundColor(0xFF1A1A1A);
			textview1.setTextColor(0xFFFFFFFF);
			textview2.setTextColor(0xFFFFFFFF);
		} else {
			dark = false;
			fordark.edit().putString("darkmode", "false").commit();
			getWindow().setStatusBarColor(0xFF5294C3);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
			linear1.setBackgroundColor(0xFFFFFFFF);
			textview1.setTextColor(0xFF000000);
			textview2.setTextColor(0xFF000000);
		}
	}
	public void _ProgresbarShow(final String _title) {
		prog = new ProgressDialog(ProfileActivity.this);
		prog.setMax(100);
		prog.setMessage(_title);
		prog.setIndeterminate(true);
		prog.setCancelable(false);
		prog.show();
	}
	
	
	public void _ProgresbarDimiss() {
		if(prog != null)
		{
			prog.dismiss();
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