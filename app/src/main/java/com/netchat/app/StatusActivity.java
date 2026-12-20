package com.netchat.app;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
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
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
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
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.io.File;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class StatusActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String Message = "";
	private double Position = 0;
	private double Progresso = 0;
	private double tempo = 0;
	private String childkey = "";
	private boolean IsVideo = false;
	private String Name = "";
	private boolean Runing = false;
	private HashMap<String, Object> chat = new HashMap<>();
	private String chatKey = "";
	private double Tempo = 0;
	private double Venceu = 0;
	private HashMap<String, Object> map1 = new HashMap<>();
	private String uid = "";
	private String cor = "";
	
	private ArrayList<HashMap<String, Object>> listMap = new ArrayList<>();
	private ArrayList<String> Tamanho = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listViews = new ArrayList<>();
	private ArrayList<String> views = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listChat = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listProgress = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear_backgroud_option;
	private ImageView imageview1;
	private VideoView videoview1;
	private LinearLayout linear_status_text;
	private TextView textview5;
	private LinearLayout linear4;
	private LinearLayout linear5;
	private GridView gridview1;
	private ListView listview1;
	private LinearLayout linear9;
	private LinearLayout linear_number_views;
	private LinearLayout linear3;
	private LinearLayout linear8;
	private LinearLayout linear_send_message;
	private ImageView imageview5;
	private TextView text_total_views;
	private ImageView imageview2;
	private LinearLayout linear6;
	private TextView textview1;
	private TextView textview2;
	private TextView textview3;
	private TextView textview4;
	
	private DatabaseReference Status = _firebase.getReference("Status");
	private ChildEventListener _Status_child_listener;
	private Calendar date = Calendar.getInstance();
	private TimerTask Loading;
	private SharedPreferences status;
	private Intent intent = new Intent();
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private Calendar deta = Calendar.getInstance();
	private SharedPreferences data;
	private DatabaseReference Chat = _firebase.getReference("Chat");
	private ChildEventListener _Chat_child_listener;
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private SharedPreferences name;
	private SharedPreferences fhoto;
	private Calendar dateNow = Calendar.getInstance();
	private StorageReference Files = _firebase_storage.getReference("Files");
	private OnCompleteListener<Uri> _Files_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Files_download_success_listener;
	private OnSuccessListener _Files_delete_success_listener;
	private OnProgressListener _Files_upload_progress_listener;
	private OnProgressListener _Files_download_progress_listener;
	private OnFailureListener _Files_failure_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.status);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1000);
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
		linear1 = findViewById(R.id.linear1);
		linear_backgroud_option = findViewById(R.id.linear_backgroud_option);
		imageview1 = findViewById(R.id.imageview1);
		videoview1 = findViewById(R.id.videoview1);
		MediaController videoview1_controller = new MediaController(this);
		videoview1.setMediaController(videoview1_controller);
		linear_status_text = findViewById(R.id.linear_status_text);
		textview5 = findViewById(R.id.textview5);
		linear4 = findViewById(R.id.linear4);
		linear5 = findViewById(R.id.linear5);
		gridview1 = findViewById(R.id.gridview1);
		listview1 = findViewById(R.id.listview1);
		linear9 = findViewById(R.id.linear9);
		linear_number_views = findViewById(R.id.linear_number_views);
		linear3 = findViewById(R.id.linear3);
		linear8 = findViewById(R.id.linear8);
		linear_send_message = findViewById(R.id.linear_send_message);
		imageview5 = findViewById(R.id.imageview5);
		text_total_views = findViewById(R.id.text_total_views);
		imageview2 = findViewById(R.id.imageview2);
		linear6 = findViewById(R.id.linear6);
		textview1 = findViewById(R.id.textview1);
		textview2 = findViewById(R.id.textview2);
		textview3 = findViewById(R.id.textview3);
		textview4 = findViewById(R.id.textview4);
		status = getSharedPreferences("status", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		name = getSharedPreferences("name", Activity.MODE_PRIVATE);
		fhoto = getSharedPreferences("fhoto", Activity.MODE_PRIVATE);
		
		linear1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				listProgress.get((int)Position).put("progresso", "100");
				Progresso = 0;
				Position++;
				_Proximo();
			}
		});
		
		videoview1.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
			@Override
			public void onCompletion(MediaPlayer _mediaPlayer) {
				if (Progresso < 100) {
					listProgress.get((int)Position).put("progresso", "100");
					Progresso = 0;
					Position++;
					_Proximo();
				}
			}
		});
		
		linear_number_views.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				Runing = false;
				if (listMap.get((int)Position).containsKey("lista")) {
					listViews = new Gson().fromJson(listMap.get((int)Position).get("lista").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				}
				final com.google.android.material.bottomsheet.BottomSheetDialog b_base = new com.google.android.material.bottomsheet.BottomSheetDialog(StatusActivity.this);
				
				View laBase = getLayoutInflater().inflate(R.layout.layout_list_views_status, null);
				
				b_base.setContentView(laBase);
				
				final LinearLayout linear_list_views = (LinearLayout) laBase.findViewById(R.id.linear_list_views);
				
				final TextView text_total_views = (TextView) laBase.findViewById(R.id.text_total_views);
				
				final ImageView delete = (ImageView) laBase.findViewById(R.id.image_delete_status);
				
				text_total_views.setText(String.valueOf((long)(listViews.size())).concat(" Views"));
				
				ListView ls1 = new ListView(StatusActivity.this);
				
				ls1.setLayoutParams(new LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT));
				
				ls1.setAdapter(new Listview1Adapter(listViews));
				
				linear_list_views.addView(ls1);
				
				b_base.setOnDismissListener(new DialogInterface.OnDismissListener() {
					@Override
					public void onDismiss(DialogInterface dialogInterface) {
						Runing = true; // Defina o valor de isRunning como false quando o BottomSheetDialog for fechado.
					}
				});
				
				
				
				delete.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						
						b_base.dismiss();
						if (Position == (listMap.size() - 1)) {
							Loading.cancel();
							if (!listMap.get((int)Position).get("tipo").toString().equals("texto")) {
								_firebase_storage.getReferenceFromUrl(listMap.get((int)Position).get("url").toString()).delete().addOnSuccessListener(_Files_delete_success_listener).addOnFailureListener(_Files_failure_listener);
							}
							listMap.remove((int)(Position));
							listProgress.remove((int)(Position));
							gridview1.setAdapter(new Gridview1Adapter(listProgress));
							gridview1.setNumColumns((int)listProgress.size());
							finish();
						} else {
							if (!listMap.get((int)Position).get("tipo").toString().equals("texto")) {
								_firebase_storage.getReferenceFromUrl(listMap.get((int)Position).get("url").toString()).delete().addOnSuccessListener(_Files_delete_success_listener).addOnFailureListener(_Files_failure_listener);
							}
							listMap.remove((int)(Position));
							listProgress.remove((int)(Position));
							gridview1.setAdapter(new Gridview1Adapter(listProgress));
							SKUtil.showMessage(getApplicationContext(), "Deleted");
							gridview1.setNumColumns((int)listProgress.size());
						}
						map = new HashMap<>();
						map.put("status", new Gson().toJson(listMap));
						map.put("atualizar", "true");
						Status.child(childkey).updateChildren(map);
						status.edit().putString(childkey, String.valueOf((long)(listMap.size()))).commit();
						
					}
				});
				
				b_base.show();
			}
		});
		
		linear_send_message.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
				final AlertDialog dialog = new AlertDialog.Builder(StatusActivity.this).create();
				LayoutInflater inflater = getLayoutInflater();
				
				View convertView = (View) inflater.inflate(R.layout.layout_reply_status, null);
				dialog.setView(convertView);
				
				
				
				
				LinearLayout edittext = 
				(LinearLayout)
				convertView.findViewById(R.id.linear2);
				
				
				Button btn1 = (Button) convertView.findViewById(R.id.button1);//on custome_dialog
				
				Button btn2 = (Button) convertView.findViewById(R.id.button2);//on custome_dialog
				
				
				final EditText myedit = new EditText(StatusActivity.this); myedit.setHint("Write a comment"); myedit.setLayoutParams(new LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT)); edittext.addView(myedit);
				
				myedit.setBackgroundColor(0xFFFFFFFF);
				dialog.setCancelable(false);
				btn1.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						
						Name = myedit.getText().toString().trim();
						if (Name.trim().equals("")) {
							SKUtil.showMessage(getApplicationContext(), "Write a comment");
						} else {
							if (chatKey.equals("")) {
								chatKey = listMap.get((int)Position).get("uid").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid());
							}
							chat = new HashMap<>();
							chat.put("nome", data.getString("nome", ""));
							chat.put("foto_perfil", data.getString("foto", ""));
							chat.put("random_color", "0");
							chat.put("msg", Name);
							chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
							chat.put("token", data.getString("token", ""));
							chat.put("autor", listMap.get((int)Position).get("nome").toString());
							if (listMap.get((int)Position).get("descrição").toString().equals("")) {
								chat.put("resposta", "Your statuses");
							} else {
								chat.put("resposta", listMap.get((int)Position).get("descrição").toString());
							}
							if (!listMap.get((int)Position).get("tipo").toString().equals("texto")) {
								chat.put("resposta_imagem", listMap.get((int)Position).get("url").toString());
								chat.put("resposta_data", "");
							}
							chat.put("dono", "");
							chat.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
							chat.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
							chat.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
							chat.put("visto", "false");
							chat.put("ID", Chat.push().getKey());
							listChat.add(chat);
							date = Calendar.getInstance();
							map = new HashMap<>();
							map.put("chat-key", chatKey);
							map.put("msg", Name.trim());
							map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
							map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
							map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
							map.put("último", data.getString("nome", ""));
							map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
							map.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
							map.put("visto", "false");
							map.put("chat", new Gson().toJson(listChat));
							map.put("tamanho", String.valueOf((long)(listChat.size())));
							map.put("mídia", "");
							map.put("mostrar_eventos", "false");
							Chat.child(chatKey).updateChildren(map);
							name.edit().putString(chatKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), listMap.get((int)Position).get("nome").toString()).commit();
							fhoto.edit().putString(chatKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), listMap.get((int)Position).get("foto").toString()).commit();
							dialog.dismiss();
							Runing = true;
							SKUtil.showMessage(getApplicationContext(), "Sent!!");
						}
					}
					
				});
				btn2.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						
						dialog.dismiss();
						Runing = true;
					}
					
				});
				dialog.show();
				Runing = false;
			}
		});
		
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
		
		_Chat_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.contains(getIntent().getStringExtra("uid")) && _childKey.contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					chatKey = _childValue.get("chat-key").toString();
					listChat = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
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
		Chat.addChildEventListener(_Chat_child_listener);
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(getIntent().getStringExtra("uid"))) {
						if (!_childValue.get("foto").toString().equals("")) {
							Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(imageview2);
						}
						textview1.setText(_childValue.get("nome").toString());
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
		
		_Files_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Files_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Files_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				
			}
		};
		
		_Files_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Files_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				SKUtil.showMessage(getApplicationContext(), "Deleted");
			}
		};
		
		_Files_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
		
		Auth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Auth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Auth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		android.graphics.drawable.GradientDrawable EGFHDAJ = new android.graphics.drawable.GradientDrawable();
		EGFHDAJ.setColor(Color.parseColor("#00000000"));
		EGFHDAJ.setCornerRadius(10);
		EGFHDAJ.setStroke(3, Color.parseColor("#FFFFFFFF"));
		linear_send_message.setBackground(EGFHDAJ);
		
		android.graphics.drawable.GradientDrawable JFFABIG = new android.graphics.drawable.GradientDrawable();
		JFFABIG.setColor(Color.parseColor("#FF000000"));
		JFFABIG.setCornerRadius(100f);
		imageview2.setClipToOutline(true);
		imageview2.setBackground(JFFABIG);
		android.graphics.drawable.GradientDrawable EIIHJFG = new android.graphics.drawable.GradientDrawable();
		int EIIHJFGADD[] = new int[]{ Color.parseColor("#FF000000"), Color.parseColor("#00000000") };
		EIIHJFG.setColors(EIIHJFGADD);
		EIIHJFG.setOrientation(android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP);
		EIIHJFG.setCornerRadius(0);
		linear5.setBackground(EIIHJFG);
		Runing = true;
		Progresso = 0;
		linear_number_views.setVisibility(View.INVISIBLE);
		linear_send_message.setVisibility(View.GONE);
		if (getIntent().getStringExtra("uid").equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
			linear_number_views.setVisibility(View.VISIBLE);
			linear_send_message.setVisibility(View.GONE);
		} else {
			linear_number_views.setVisibility(View.GONE);
			linear_send_message.setVisibility(View.VISIBLE);
		}
		try {
			childkey = getIntent().getStringExtra("childkey");
			listMap = new Gson().fromJson(getIntent().getStringExtra("status"), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			listProgress = new Gson().fromJson(getIntent().getStringExtra("status"), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			if (listMap.size() > Double.parseDouble(status.getString(childkey, ""))) {
				Position = Double.parseDouble(status.getString(childkey, ""));
			} else {
				Position = 0;
			}
			_Proximo();
			gridview1.setAdapter(new Gridview1Adapter(listProgress));
			gridview1.setNumColumns((int)listProgress.size());
			Loading = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							if (Runing) {
								if (IsVideo) {
									Progresso = Progresso + 1;
								} else {
									Progresso = Progresso + 4;
								}
								listProgress.get((int)Position).put("progresso", String.valueOf((long)(Progresso)));
								gridview1.setAdapter(new Gridview1Adapter(listProgress));
								if ((Progresso == 100) || (Progresso > 100)) {
									Progresso = 0;
									Position++;
									_Proximo();
								}
							}
						}
					});
				}
			};
			_timer.scheduleAtFixedRate(Loading, (int)(200), (int)(200));
		} catch(Exception _e){
		}
	}
	
	@Override
	public void onBackPressed() {
		Position = 0;
		Loading.cancel();
		finish();
	}
	public void _Proximo() {
		try {
			if (listMap.get((int)Position).get("tipo").toString().equals("video")) {
				videoview1.setVideoURI(Uri.parse(listMap.get((int)Position).get("url").toString()));
				videoview1.start();
				videoview1.setVisibility(View.VISIBLE);
				imageview1.setVisibility(View.GONE);
				linear_status_text.setVisibility(View.GONE);
				
			} else {
				if (listMap.get((int)Position).get("tipo").toString().equals("imagem")) {
					Glide.with(getApplicationContext()).load(Uri.parse(listMap.get((int)Position).get("url").toString())).into(imageview1);
					imageview1.setVisibility(View.VISIBLE);
					videoview1.setVisibility(View.GONE);
					linear_status_text.setVisibility(View.GONE);
					
				} else {
					Glide.with(getApplicationContext()).load(Uri.parse(listMap.get((int)Position).get("url").toString())).into(imageview1);
					textview5.setText(listMap.get((int)Position).get("descrição").toString());
					cor = listMap.get((int)Position).get("cor").toString();
					android.graphics.drawable.GradientDrawable BJCHAHF = new android.graphics.drawable.GradientDrawable();
					BJCHAHF.setColor(Color.parseColor(cor));
					BJCHAHF.setCornerRadius(0);
					linear_status_text.setBackground(BJCHAHF);
					linear_status_text.setVisibility(View.VISIBLE);
					imageview1.setVisibility(View.GONE);
					videoview1.setVisibility(View.GONE);
					
				}
			}
			textview3.setClickable(true);
			android.text.util.Linkify.addLinks(textview3, android.text.util.Linkify.ALL);
			textview3.setLinkTextColor(Color.parseColor("#FF03A9F4"));
			textview3.setLinksClickable(true);
			
			listViews = new Gson().fromJson(listMap.get((int)Position).get("lista").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			text_total_views.setText(String.valueOf((long)(listViews.size())).concat(" seen"));
			dateNow = Calendar.getInstance();
			date.setTimeInMillis((long)(Double.parseDouble(listMap.get((int)Position).get("tempo").toString())));
			Tempo = dateNow.getTimeInMillis() - Double.parseDouble(listMap.get((int)Position).get("tempo").toString());
			if (Tempo < 60000) {
				if ((Tempo / 1000) < 2) {
					textview2.setText("Just now");
				} else {
					textview2.setText(String.valueOf((long)(Tempo / 1000)).concat(" seconds ago"));
				}
			} else {
				if (Tempo < (60 * 60000)) {
					if ((Tempo / 60000) < 2) {
						textview2.setText("a few minutes ago");
					} else {
						textview2.setText(String.valueOf((long)(Tempo / 60000)).concat("  minutes ago"));
					}
				} else {
					if (new SimpleDateFormat("dd").format(dateNow.getTime()).equals(new SimpleDateFormat("dd").format(date.getTime()))) {
						textview2.setText("Today".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
					} else {
						textview2.setText("Yesterday".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
					}
				}
			}
			Tamanho.add("");
			status.edit().putString(childkey, String.valueOf((long)(listMap.size()))).commit();
			if (!listMap.get((int)Position).get("p_views").toString().contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
				if (!listMap.get((int)Position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					try {
						listMap.get((int)Position).put("views", String.valueOf((long)(Double.parseDouble(listMap.get((int)Position).get("views").toString()) + 1)));
						listMap.get((int)Position).put("p_views", listMap.get((int)Position).get("p_views").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
						if (listMap.get((int)Position).containsKey("lista")) {
							_Views(listMap.get((int)Position).get("lista").toString());
						}
						map = new HashMap<>();
						map.put("status", new Gson().toJson(listMap));
						map.put("atualizar", "false");
						Status.child(childkey).updateChildren(map);
					} catch(Exception _e){
					}
				}
			}
			if (listMap.get((int)Position).get("tipo").toString().equals("video")) {
				IsVideo = true;
			} else {
				IsVideo = false;
			}
		} catch(Exception _e){
			
			
			_Finalizar();
		}
	}
	
	
	public void _Finalizar() {
		try {
			Loading.cancel();
			Position = 0;
			for(int _repeat57 = 0; _repeat57 < (int)(listMap.size()); _repeat57++) {
				if (((dateNow.getTimeInMillis() - Double.parseDouble(listMap.get((int)Position).get("tempo").toString())) / (60 * 60000)) > 24) {
					if (!listMap.get((int)Position).get("tipo").toString().equals("texto")) {
						_firebase_storage.getReferenceFromUrl(listMap.get((int)Position).get("url").toString()).delete().addOnSuccessListener(_Files_delete_success_listener).addOnFailureListener(_Files_failure_listener);
					}
					status.edit().putString(childkey, String.valueOf((long)(listMap.size()))).commit();
					uid = listMap.get((int)Position).get("uid").toString();
					SKUtil.showMessage(getApplicationContext(), "deleted");
					listMap.remove((int)(Position));
					map = new HashMap<>();
					map.put("status", new Gson().toJson(listMap));
					map.put("atualizar", "false");
					Status.child(uid).updateChildren(map);
				}
				Position++;
			}
			if (listMap.size() == 1) {
				
			}
			finish();
		} catch(Exception _e){
			Loading.cancel();
			listMap.clear();
			map = new HashMap<>();
			map.put("status", new Gson().toJson(listMap));
			map.put("atualizar", "false");
			Status.child(getIntent().getStringExtra("childkey")).updateChildren(map);
			finish();
			SKUtil.showMessage(getApplicationContext(), "Completion error");
		}
	}
	
	
	public void _Views(final String _listViews) {
		listViews = new Gson().fromJson(_listViews, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		map = new HashMap<>();
		map.put("nome", data.getString("nome", ""));
		map.put("foto", data.getString("foto", ""));
		map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
		map.put("tempo", String.valueOf((long)(dateNow.getTimeInMillis())));
		listViews.add((int)0, map);
		listMap.get((int)Position).put("lista", new Gson().toJson(listViews));
	}
	
	
	public void _ProgressBarColour(final ProgressBar _progressbar, final String _color) {
		if (android.os.Build.VERSION.SDK_INT >=21) {
			_progressbar.getIndeterminateDrawable() .setColorFilter(Color.parseColor(_color), PorterDuff.Mode.SRC_IN);
		}
	}
	
	public class Gridview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Gridview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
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
				_view = _inflater.inflate(R.layout.layout_status_progrees, null);
			}
			
			final ProgressBar progressbar1 = _view.findViewById(R.id.progressbar1);
			
			_ProgressBarColour(progressbar1, "#ffffff");
			progressbar1.setProgress((int)Double.parseDouble(_data.get((int)_position).get("progresso").toString()));
			
			return _view;
		}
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
				_view = _inflater.inflate(R.layout.layout_list_views, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final de.hdodenhof.circleimageview.CircleImageView circleimageview1 = _view.findViewById(R.id.circleimageview1);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final LinearLayout linear5 = _view.findViewById(R.id.linear5);
			final LinearLayout linear4 = _view.findViewById(R.id.linear4);
			final TextView text_user_name = _view.findViewById(R.id.text_user_name);
			final TextView text_message_user = _view.findViewById(R.id.text_message_user);
			
			try {
				circleimageview1.setImageResource(R.drawable.icon_user_profile);
				text_user_name.setText(_data.get((int)_position).get("nome").toString());
				if (!_data.get((int)_position).get("foto").toString().equals("")) {
					Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("foto").toString())).into(circleimageview1);
				}
				dateNow = Calendar.getInstance();
				date.setTimeInMillis((long)(Double.parseDouble(_data.get((int)_position).get("tempo").toString())));
				Tempo = dateNow.getTimeInMillis() - Double.parseDouble(_data.get((int)_position).get("tempo").toString());
				if (Tempo < 60000) {
					if ((Tempo / 1000) < 2) {
						text_message_user.setText("Just now");
					} else {
						text_message_user.setText("seen earlier".concat(String.valueOf((long)(Tempo / 1000)).concat(" seconds")));
					}
				} else {
					if (Tempo < (60 * 60000)) {
						if ((Tempo / 60000) < 2) {
							text_message_user.setText("seen a few minutes ago");
						} else {
							text_message_user.setText("seen today at ".concat(String.valueOf((long)(Tempo / 60000)).concat(" minutes")));
						}
					} else {
						if (new SimpleDateFormat("dd").format(dateNow.getTime()).equals(new SimpleDateFormat("dd").format(date.getTime()))) {
							text_message_user.setText("seen today at".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
						} else {
							text_message_user.setText("seen yesterday".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
						}
					}
				}
			} catch(Exception _e){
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